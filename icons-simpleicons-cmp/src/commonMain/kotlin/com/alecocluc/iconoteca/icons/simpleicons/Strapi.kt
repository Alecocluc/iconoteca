package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Strapi: ImageVector
    get() {
        if (_Strapi != null) {
            return _Strapi!!
        }
        _Strapi = ImageVector.Builder(
            name = "Strapi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.32f, 0f)
                curveToRelative(-3.922f, 0f, -5.882f, 0f, -7.1f, 1.219f)
                curveTo(0f, 2.438f, 0f, 4.399f, 0f, 8.32f)
                verticalLineToRelative(7.36f)
                curveToRelative(0f, 3.922f, 0f, 5.882f, 1.219f, 7.101f)
                curveTo(2.438f, 24f, 4.399f, 24f, 8.32f, 24f)
                horizontalLineToRelative(7.36f)
                curveToRelative(3.922f, 0f, 5.882f, 0f, 7.101f, -1.219f)
                curveTo(24f, 21.562f, 24f, 19.601f, 24f, 15.68f)
                verticalLineTo(8.32f)
                curveToRelative(0f, -3.922f, 0f, -5.882f, -1.219f, -7.101f)
                curveTo(21.562f, 0f, 19.601f, 0f, 15.68f, 0f)
                horizontalLineTo(8.32f)
                close()
                moveToRelative(0.41f, 7.28f)
                horizontalLineToRelative(7.83f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, 0.16f, 0.16f)
                verticalLineToRelative(7.83f)
                horizontalLineToRelative(-3.87f)
                verticalLineToRelative(-3.71f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.313f, -0.398f)
                lineToRelative(-0.086f, -0.012f)
                horizontalLineToRelative(-3.72f)
                verticalLineTo(7.28f)
                close()
                moveToRelative(-0.5f, 0.25f)
                verticalLineToRelative(3.87f)
                horizontalLineTo(4.553f)
                arcToRelative(0.08f, 0.08f, 0f, false, true, -0.057f, -0.136f)
                lineTo(8.23f, 7.529f)
                close()
                moveToRelative(0.25f, 4.12f)
                horizontalLineToRelative(3.87f)
                verticalLineToRelative(3.87f)
                horizontalLineTo(8.64f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, -0.16f, -0.16f)
                verticalLineToRelative(-3.71f)
                close()
                moveToRelative(4.12f, 4.12f)
                horizontalLineToRelative(3.87f)
                lineToRelative(-3.734f, 3.734f)
                arcToRelative(0.08f, 0.08f, 0f, false, true, -0.136f, -0.057f)
                verticalLineTo(15.77f)
                close()
            }
        }.build()
        return _Strapi!!
    }

@Suppress("ObjectPropertyName")
private var _Strapi: ImageVector? = null
