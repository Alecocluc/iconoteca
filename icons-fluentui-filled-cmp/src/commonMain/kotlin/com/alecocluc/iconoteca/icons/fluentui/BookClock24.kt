package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookClock24: ImageVector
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
                moveTo(11.75f, 11.38f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0.69f, 0.62f)
                horizontalLineToRelative(1.31f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                horizontalLineTo(13f)
                verticalLineTo(9.12f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.25f, 0f)
                verticalLineToRelative(2.26f)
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
                moveTo(12.38f, 6f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, 9.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, -9.5f)
                close()
            }
        }.build()
        return _BookClock24!!
    }

@Suppress("ObjectPropertyName")
private var _BookClock24: ImageVector? = null
