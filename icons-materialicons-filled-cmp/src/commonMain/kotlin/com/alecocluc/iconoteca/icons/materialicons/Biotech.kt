package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Biotech: ImageVector
    get() {
        if (_Biotech != null) {
            return _Biotech!!
        }
        _Biotech = ImageVector.Builder(
            name = "Biotech",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 19f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                curveToRelative(0f, -1.09f, 0.59f, -2.04f, 1.46f, -2.56f)
                curveTo(8.17f, 9.03f, 8f, 8.54f, 8f, 8f)
                curveToRelative(0f, -0.21f, 0.04f, -0.42f, 0.09f, -0.62f)
                arcTo(5.01f, 5.01f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.56f, 5.51f)
                curveTo(11.91f, 5.54f, 13f, 6.64f, 13f, 8f)
                curveToRelative(0f, 0.75f, -0.33f, 1.41f, -0.85f, 1.87f)
                lineToRelative(0.59f, 1.62f)
                lineToRelative(0.94f, -0.34f)
                lineToRelative(0.34f, 0.94f)
                lineToRelative(1.88f, -0.68f)
                lineToRelative(-0.34f, -0.94f)
                lineToRelative(0.94f, -0.34f)
                lineToRelative(-2.74f, -7.53f)
                lineToRelative(-0.94f, 0.34f)
                lineToRelative(-0.34f, -0.94f)
                lineToRelative(-1.88f, 0.68f)
                lineToRelative(0.34f, 0.94f)
                lineToRelative(-0.94f, 0.35f)
                lineToRelative(0.56f, 1.54f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _Biotech!!
    }

@Suppress("ObjectPropertyName")
private var _Biotech: ImageVector? = null
