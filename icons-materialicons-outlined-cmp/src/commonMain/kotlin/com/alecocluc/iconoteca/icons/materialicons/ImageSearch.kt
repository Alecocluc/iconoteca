package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ImageSearch: ImageVector
    get() {
        if (_ImageSearch != null) {
            return _ImageSearch!!
        }
        _ImageSearch = ImageVector.Builder(
            name = "ImageSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.02f)
                curveToRelative(0.05f, -0.71f, 0.22f, -1.38f, 0.48f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(-1.5f, 5f)
                horizontalLineToRelative(-11f)
                lineToRelative(2.75f, -3.53f)
                lineToRelative(1.96f, 2.36f)
                lineToRelative(2.75f, -3.54f)
                lineTo(16.5f, 18f)
                close()
                moveToRelative(2.8f, -9.11f)
                curveToRelative(0.44f, -0.7f, 0.7f, -1.51f, 0.7f, -2.39f)
                curveTo(20f, 4.01f, 17.99f, 2f, 15.5f, 2f)
                reflectiveCurveTo(11f, 4.01f, 11f, 6.5f)
                reflectiveCurveToRelative(2.01f, 4.5f, 4.49f, 4.5f)
                curveToRelative(0.88f, 0f, 1.7f, -0.26f, 2.39f, -0.7f)
                lineTo(21f, 13.42f)
                lineTo(22.42f, 12f)
                lineTo(19.3f, 8.89f)
                close()
                moveTo(15.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ImageSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSearch: ImageVector? = null
