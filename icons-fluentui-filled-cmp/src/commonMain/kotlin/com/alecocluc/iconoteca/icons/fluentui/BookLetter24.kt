package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookLetter24: ImageVector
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
                moveToRelative(12.5f, 8.74f)
                lineToRelative(1.12f, 2.76f)
                horizontalLineToRelative(-2.24f)
                lineToRelative(1.12f, -2.76f)
                close()
                moveTo(4f, 4.5f)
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
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                close()
                moveTo(12.5f, 6f)
                curveToRelative(0.3f, 0f, 0.58f, 0.18f, 0.7f, 0.47f)
                lineToRelative(3.24f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, 0.56f)
                lineTo(14.23f, 13f)
                horizontalLineToRelative(-3.46f)
                lineToRelative(-0.83f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.56f)
                lineToRelative(3.25f, -8f)
                arcTo(0.75f, 0.75f, 0f, false, true, 12.5f, 6f)
                close()
            }
        }.build()
        return _BookLetter24!!
    }

@Suppress("ObjectPropertyName")
private var _BookLetter24: ImageVector? = null
