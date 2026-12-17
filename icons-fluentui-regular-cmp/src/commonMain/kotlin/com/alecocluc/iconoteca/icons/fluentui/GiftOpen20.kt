package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftOpen20: ImageVector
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
                moveTo(13.5f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(5f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, -0.43f)
                lineToRelative(-2.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.52f, 0.86f)
                lineTo(4f, 11.38f)
                verticalLineToRelative(4.12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.12f)
                lineToRelative(1.74f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.52f, -0.86f)
                lineToRelative(-2.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0.43f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 15.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(16.5f, 5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-7f, 0f)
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
            }
        }.build()
        return _GiftOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen20: ImageVector? = null
