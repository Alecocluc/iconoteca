package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookClock24: ImageVector
    get() {
        if (_BookClock24 != null) {
            return _BookClock24!!
        }
        _BookClock24 = ImageVector.Builder(
            name = "BookClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9.13f)
                verticalLineToRelative(1.62f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                horizontalLineToRelative(-1.37f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -0.63f, -0.63f)
                verticalLineTo(9.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.25f, 0f)
                close()
                moveTo(12.37f, 6f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, 9.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, -9.5f)
                close()
                moveToRelative(-3.5f, 4.75f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(14.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(5.5f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _BookClock24!!
    }

@Suppress("ObjectPropertyName")
private var _BookClock24: ImageVector? = null
