package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AttachFile: ImageVector
    get() {
        if (_AttachFile != null) {
            return _AttachFile!!
        }
        _AttachFile = ImageVector.Builder(
            name = "AttachFile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 6.75f)
                verticalLineToRelative(10.58f)
                curveToRelative(0f, 2.09f, -1.53f, 3.95f, -3.61f, 4.15f)
                arcTo(3.993f, 3.993f, 0f, false, true, 8.5f, 17.5f)
                verticalLineTo(5.14f)
                curveToRelative(0f, -1.31f, 0.94f, -2.5f, 2.24f, -2.63f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 5f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                verticalLineToRelative(8.61f)
                curveToRelative(0f, 1.31f, 0.94f, 2.5f, 2.24f, 2.63f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 15.5f)
                verticalLineTo(5.17f)
                curveToRelative(0f, -2.09f, -1.53f, -3.95f, -3.61f, -4.15f)
                arcTo(3.998f, 3.998f, 0f, false, false, 7f, 5f)
                verticalLineToRelative(12.27f)
                curveToRelative(0f, 2.87f, 2.1f, 5.44f, 4.96f, 5.71f)
                curveToRelative(3.29f, 0.3f, 6.04f, -2.26f, 6.04f, -5.48f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _AttachFile!!
    }

@Suppress("ObjectPropertyName")
private var _AttachFile: ImageVector? = null
