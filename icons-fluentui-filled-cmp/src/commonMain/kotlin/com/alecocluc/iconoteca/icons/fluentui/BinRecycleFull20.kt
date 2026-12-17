package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinRecycleFull20: ImageVector
    get() {
        if (_BinRecycleFull20 != null) {
            return _BinRecycleFull20!!
        }
        _BinRecycleFull20 = ImageVector.Builder(
            name = "BinRecycleFull20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.2f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.3f)
                lineTo(6.34f, 2.06f)
                arcToRelative(0.2f, 0.2f, 0f, false, false, -0.35f, 0.15f)
                close()
                moveTo(5f, 4f)
                verticalLineTo(2.2f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 2.06f, -0.85f)
                lineTo(9f, 3.3f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.56f)
                lineToRelative(-1.35f, 11.67f)
                arcTo(2f, 2f, 0f, false, true, 13.16f, 18f)
                horizontalLineTo(6.84f)
                arcToRelative(2f, 2f, 0f, false, true, -1.99f, -1.77f)
                lineTo(3.5f, 4.56f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 4f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(9f, 0f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-2.7f, 3.75f)
                curveToRelative(-0.58f, -1f, -2.02f, -1f, -2.6f, 0f)
                lineToRelative(-0.45f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.87f, 0.5f)
                lineToRelative(0.45f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.86f, 0f)
                lineToRelative(0.45f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.87f, -0.5f)
                lineToRelative(-0.45f, -0.78f)
                close()
                moveToRelative(0.86f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.75f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.25f)
                lineToRelative(-0.1f, -0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.87f, 0.5f)
                lineToRelative(0.1f, 0.19f)
                close()
                moveTo(9f, 12f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, -0.75f)
                lineToRelative(0.11f, -0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, -0.5f)
                lineToRelative(-0.11f, 0.19f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.27f, 13f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _BinRecycleFull20!!
    }

@Suppress("ObjectPropertyName")
private var _BinRecycleFull20: ImageVector? = null
