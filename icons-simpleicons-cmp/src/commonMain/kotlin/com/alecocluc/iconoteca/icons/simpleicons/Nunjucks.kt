package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nunjucks: ImageVector
    get() {
        if (_Nunjucks != null) {
            return _Nunjucks!!
        }
        _Nunjucks = ImageVector.Builder(
            name = "Nunjucks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(8.2f, -1.9f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(17.3f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.7f, -2.5f, -1.4f, -5f, -2.2f, -7.5f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.8f, 2.3f, 1.5f, 4.7f, 2.2f, 7.1f)
                close()
                moveTo(20.9f, 7f)
                verticalLineToRelative(11.6f)
                curveToRelative(0f, 0.2f, -0.1f, 0.7f, -0.5f, 1.1f)
                curveToRelative(-0.4f, 0.4f, -0.8f, 0.5f, -0.9f, 0.6f)
                horizontalLineToRelative(-5.1f)
                curveToRelative(-0.2f, 0f, -0.7f, -0.1f, -1f, -0.5f)
                curveToRelative(-0.4f, -0.4f, -0.5f, -0.9f, -0.6f, -1.2f)
                verticalLineToRelative(-3.8f)
                curveToRelative(1f, -0.2f, 2f, -0.5f, 3f, -0.7f)
                verticalLineToRelative(3.1f)
                horizontalLineToRelative(2.1f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                close()
                moveTo(0f, 24f)
            }
        }.build()
        return _Nunjucks!!
    }

@Suppress("ObjectPropertyName")
private var _Nunjucks: ImageVector? = null
