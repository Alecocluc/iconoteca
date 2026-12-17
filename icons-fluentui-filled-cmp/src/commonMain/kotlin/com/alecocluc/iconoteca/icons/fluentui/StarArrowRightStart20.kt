package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarArrowRightStart20: ImageVector
    get() {
        if (_StarArrowRightStart20 != null) {
            return _StarArrowRightStart20!!
        }
        _StarArrowRightStart20 = ImageVector.Builder(
            name = "StarArrowRightStart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 2.56f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.93f, 3.9f)
                lineToRelative(4.31f, 0.64f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-3.13f, 3.05f)
                lineToRelative(0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 1.05f)
                lineToRelative(-2.98f, -1.57f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -7.8f, -6.07f)
                lineTo(2.3f, 8.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.56f)
                close()
                moveTo(5.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(6.29f, 14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _StarArrowRightStart20!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowRightStart20: ImageVector? = null
