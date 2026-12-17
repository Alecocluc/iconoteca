package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMove24: ImageVector
    get() {
        if (_ArrowMove24 != null) {
            return _ArrowMove24!!
        }
        _ArrowMove24 = ImageVector.Builder(
            name = "ArrowMove24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.46f, 6.46f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineTo(13f, 5.4f)
                verticalLineToRelative(2.84f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineTo(9.96f, 6.46f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineTo(11.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(2.75f, 2.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                close()
                moveToRelative(-9f, 7.58f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.42f)
                lineTo(2.3f, 12.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(2.75f, -2.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineTo(5.4f, 11f)
                horizontalLineToRelative(2.84f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5.41f)
                lineToRelative(1.05f, 1.04f)
                close()
                moveToRelative(12.5f, 1.42f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineTo(18.6f, 13f)
                horizontalLineToRelative(-2.84f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.84f)
                lineToRelative(-1.05f, -1.04f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(2.75f, 2.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-2.75f, 2.75f)
                close()
                moveTo(11f, 18.59f)
                verticalLineToRelative(-2.84f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2.84f)
                lineToRelative(1.04f, -1.05f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineTo(12.7f, 21.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-2.75f, -2.75f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.42f)
                lineTo(11f, 18.6f)
                close()
            }
        }.build()
        return _ArrowMove24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMove24: ImageVector? = null
