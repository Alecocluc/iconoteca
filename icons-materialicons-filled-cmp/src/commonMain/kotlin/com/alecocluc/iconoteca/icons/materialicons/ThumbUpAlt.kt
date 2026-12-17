package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ThumbUpAlt: ImageVector
    get() {
        if (_ThumbUpAlt != null) {
            return _ThumbUpAlt!!
        }
        _ThumbUpAlt = ImageVector.Builder(
            name = "ThumbUpAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 20f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(2f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(19.83f, -7.12f)
                curveToRelative(0.11f, -0.25f, 0.17f, -0.52f, 0.17f, -0.8f)
                verticalLineTo(11f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-5.5f)
                lineToRelative(0.92f, -4.65f)
                curveToRelative(0.05f, -0.22f, 0.02f, -0.46f, -0.08f, -0.66f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, -0.88f, -1.22f)
                lineTo(14f, 2f)
                lineTo(7.59f, 8.41f)
                curveTo(7.21f, 8.79f, 7f, 9.3f, 7f, 9.83f)
                verticalLineToRelative(7.84f)
                arcTo(2.34f, 2.34f, 0f, false, false, 9.34f, 20f)
                horizontalLineToRelative(8.11f)
                curveToRelative(0.7f, 0f, 1.36f, -0.37f, 1.72f, -0.97f)
                lineToRelative(2.66f, -6.15f)
                close()
            }
        }.build()
        return _ThumbUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUpAlt: ImageVector? = null
