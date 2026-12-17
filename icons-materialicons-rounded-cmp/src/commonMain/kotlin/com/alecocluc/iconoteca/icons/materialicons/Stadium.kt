package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Stadium: ImageVector
    get() {
        if (_Stadium != null) {
            return _Stadium!!
        }
        _Stadium = ImageVector.Builder(
            name = "Stadium",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.11f, 5.45f)
                lineTo(3.72f, 6.64f)
                arcTo(0.502f, 0.502f, 0f, false, true, 3f, 6.19f)
                verticalLineTo(3.81f)
                curveToRelative(0f, -0.37f, 0.39f, -0.61f, 0.72f, -0.45f)
                lineTo(6.1f, 4.55f)
                curveToRelative(0.37f, 0.19f, 0.37f, 0.71f, 0.01f, 0.9f)
                close()
                moveTo(18f, 3.81f)
                verticalLineToRelative(2.38f)
                curveToRelative(0f, 0.37f, 0.39f, 0.61f, 0.72f, 0.45f)
                lineToRelative(2.38f, -1.19f)
                curveToRelative(0.37f, -0.18f, 0.37f, -0.71f, 0f, -0.89f)
                lineToRelative(-2.38f, -1.19f)
                arcToRelative(0.494f, 0.494f, 0f, false, false, -0.72f, 0.44f)
                close()
                moveToRelative(-7f, -1f)
                verticalLineToRelative(2.38f)
                curveToRelative(0f, 0.37f, 0.39f, 0.61f, 0.72f, 0.45f)
                lineToRelative(2.38f, -1.19f)
                curveToRelative(0.37f, -0.18f, 0.37f, -0.71f, 0f, -0.89f)
                lineToRelative(-2.38f, -1.19f)
                arcToRelative(0.494f, 0.494f, 0f, false, false, -0.72f, 0.44f)
                close()
                moveToRelative(-6f, 7.23f)
                curveToRelative(1.38f, 0.49f, 3.77f, 0.96f, 7f, 0.96f)
                reflectiveCurveToRelative(5.62f, -0.47f, 7f, -0.96f)
                curveTo(19f, 9.86f, 16.22f, 9f, 12f, 9f)
                reflectiveCurveToRelative(-7f, 0.86f, -7f, 1.04f)
                close()
                moveTo(14f, 17f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3.88f)
                curveToRelative(-4.06f, -0.39f, -7f, -1.54f, -7f, -2.88f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.66f, 4.48f, -3f, 10f, -3f)
                reflectiveCurveToRelative(10f, 1.34f, 10f, 3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.34f, -2.94f, 2.48f, -7f, 2.87f)
                verticalLineTo(18f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _Stadium!!
    }

@Suppress("ObjectPropertyName")
private var _Stadium: ImageVector? = null
