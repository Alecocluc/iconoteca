package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCardMultiple24: ImageVector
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
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 9f)
                curveToRelative(0f, 0.36f, 0.07f, 0.7f, 0.2f, 1f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveTo(2f, 14.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4.94f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 12.56f)
                verticalLineToRelative(4.94f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
                moveToRelative(7.5f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-8.94f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(9.5f, 12.56f)
                verticalLineToRelative(4.94f)
                close()
                moveToRelative(3.3f, -7.5f)
                horizontalLineToRelative(6.7f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 9f)
                curveToRelative(0f, 0.36f, -0.07f, 0.7f, -0.2f, 1f)
                close()
                moveToRelative(-2.3f, 0f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                close()
                moveTo(7f, 10f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                close()
                moveToRelative(0.5f, 10f)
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
