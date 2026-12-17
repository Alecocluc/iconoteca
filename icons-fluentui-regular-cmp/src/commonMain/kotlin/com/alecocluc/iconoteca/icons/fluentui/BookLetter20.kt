package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookLetter20: ImageVector
    get() {
        if (_BookLetter20 != null) {
            return _BookLetter20!!
        }
        _BookLetter20 = ImageVector.Builder(
            name = "BookLetter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(10f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-4f, 2f)
                curveToRelative(0.2f, 0f, 0.38f, 0.12f, 0.46f, 0.3f)
                lineToRelative(3f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, 0.4f)
                lineToRelative(-0.73f, -1.7f)
                horizontalLineTo(8.2f)
                lineToRelative(-0.73f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.4f)
                lineToRelative(3f, -7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 5f)
                close()
                moveToRelative(-1.38f, 5f)
                horizontalLineToRelative(2.76f)
                lineTo(10f, 6.77f)
                lineTo(8.62f, 10f)
                close()
            }
        }.build()
        return _BookLetter20!!
    }

@Suppress("ObjectPropertyName")
private var _BookLetter20: ImageVector? = null
