package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonMail16: ImageVector
    get() {
        if (_PersonMail16 != null) {
            return _PersonMail16!!
        }
        _PersonMail16 = ImageVector.Builder(
            name = "PersonMail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                curveToRelative(0f, 1.5f, 1.09f, 3.05f, 3f, 3.69f)
                verticalLineToRelative(-1.07f)
                curveToRelative(-1.3f, -0.55f, -2f, -1.61f, -2f, -2.62f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(5f)
                curveToRelative(0f, -0.36f, 0.1f, -0.7f, 0.27f, -1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(5f, -8.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 7f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveToRelative(3.51f, 9.43f)
                lineTo(6.01f, 9.3f)
                curveToRelative(0.1f, -0.73f, 0.73f, -1.3f, 1.49f, -1.3f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(-4.49f, 2.43f)
                close()
                moveToRelative(0.23f, 1.01f)
                lineToRelative(4.26f, -2.3f)
                verticalLineToRelative(2.86f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 13.5f)
                verticalLineToRelative(-3.05f)
                lineToRelative(4.25f, 2.48f)
                curveToRelative(0.15f, 0.09f, 0.33f, 0.1f, 0.49f, 0.01f)
                close()
            }
        }.build()
        return _PersonMail16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail16: ImageVector? = null
