package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCardMultiple24: ImageVector
    get() {
        if (_GiftCardMultiple24 != null) {
            return _GiftCardMultiple24!!
        }
        _GiftCardMultiple24 = ImageVector.Builder(
            name = "GiftCardMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(7.5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(11.5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveTo(3.5f, 7f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 9f)
                curveToRelative(0f, 0.36f, 0.07f, 0.7f, 0.2f, 1f)
                horizontalLineTo(3.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(6f, -0.3f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.3f, -3.5f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.07f, -1f, 0.2f)
                close()
                moveToRelative(1.06f, 4.8f)
                horizontalLineTo(18f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-3.44f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.72f, -1.72f)
                close()
                moveTo(8f, 12.56f)
                verticalLineTo(16f)
                horizontalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3.44f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 12.56f)
                close()
                moveTo(11.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(7f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(0.5f, 12f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, -1.5f)
                horizontalLineToRelative(11.6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(6.9f)
                arcTo(3f, 3f, 0f, false, true, 22f, 9.5f)
                verticalLineToRelative(5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _GiftCardMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCardMultiple24: ImageVector? = null
