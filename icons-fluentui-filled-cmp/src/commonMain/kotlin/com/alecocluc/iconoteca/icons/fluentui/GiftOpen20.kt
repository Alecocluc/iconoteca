package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftOpen20: ImageVector
    get() {
        if (_GiftOpen20 != null) {
            return _GiftOpen20!!
        }
        _GiftOpen20 = ImageVector.Builder(
            name = "GiftOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9.5f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 10.5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.5f, 8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 8.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 5f)
                close()
                moveToRelative(-4.45f, 5f)
                horizontalLineToRelative(1.08f)
                curveToRelative(0.39f, 0.56f, 0.93f, 1f, 1.57f, 1.25f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 13.5f)
                arcToRelative(5f, 5f, 0f, false, false, 4.77f, -3.5f)
                horizontalLineToRelative(1.18f)
                curveToRelative(0.45f, 0f, 0.9f, 0.12f, 1.28f, 0.36f)
                lineToRelative(2.03f, 1.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.52f, 0.86f)
                lineTo(16f, 11.38f)
                verticalLineToRelative(4.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineToRelative(-4.12f)
                lineToRelative(-1.74f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.52f, -0.86f)
                lineToRelative(2.03f, -1.21f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.05f, 10f)
                close()
                moveTo(17f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _GiftOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen20: ImageVector? = null
