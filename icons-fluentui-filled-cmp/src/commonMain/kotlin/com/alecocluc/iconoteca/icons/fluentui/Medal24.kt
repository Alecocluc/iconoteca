package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Medal24: ImageVector
    get() {
        if (_Medal24 != null) {
            return _Medal24!!
        }
        _Medal24 = ImageVector.Builder(
            name = "Medal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 14f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(5.8f, -11.91f)
                curveToRelative(0.7f, 0.16f, 1.33f, 0.56f, 1.79f, 1.13f)
                lineToRelative(0.7f, 0.88f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0.16f, 3.83f)
                lineToRelative(-4.3f, 6.46f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -3.92f, -1.89f)
                lineToRelative(0.4f, -0.58f)
                lineToRelative(4.93f, -7.42f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 0.24f, -2.41f)
                close()
                moveToRelative(-11.6f, 0f)
                arcToRelative(2.57f, 2.57f, 0f, false, false, 0.23f, 2.41f)
                lineToRelative(5.34f, 8f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -3.91f, 1.89f)
                lineTo(3.55f, 7.93f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0.16f, -3.83f)
                lineToRelative(0.7f, -0.88f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.2f, 2.1f)
                close()
                moveTo(15.42f, 2f)
                arcToRelative(1.07f, 1.07f, 0f, false, true, 0.9f, 1.67f)
                lineTo(14.76f, 6f)
                horizontalLineTo(9.23f)
                lineTo(7.68f, 3.67f)
                arcTo(1.08f, 1.08f, 0f, false, true, 8.58f, 2f)
                horizontalLineToRelative(6.84f)
                close()
            }
        }.build()
        return _Medal24!!
    }

@Suppress("ObjectPropertyName")
private var _Medal24: ImageVector? = null
