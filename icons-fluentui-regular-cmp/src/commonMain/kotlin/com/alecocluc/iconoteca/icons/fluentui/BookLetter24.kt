package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookLetter24: ImageVector
    get() {
        if (_BookLetter24 != null) {
            return _BookLetter24!!
        }
        _BookLetter24 = ImageVector.Builder(
            name = "BookLetter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 6f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.18f, -0.7f, 0.47f)
                lineToRelative(-3.24f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.38f, 0.56f)
                lineToRelative(0.83f, -2.03f)
                horizontalLineToRelative(3.46f)
                lineToRelative(0.83f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.56f)
                lineToRelative(-3.25f, -8f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12.5f, 6f)
                close()
                moveToRelative(-1.12f, 5.5f)
                lineToRelative(1.12f, -2.76f)
                lineToRelative(1.12f, 2.76f)
                horizontalLineToRelative(-2.24f)
                close()
                moveTo(4f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(14.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(5.5f, 18f)
                horizontalLineTo(19f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _BookLetter24!!
    }

@Suppress("ObjectPropertyName")
private var _BookLetter24: ImageVector? = null
