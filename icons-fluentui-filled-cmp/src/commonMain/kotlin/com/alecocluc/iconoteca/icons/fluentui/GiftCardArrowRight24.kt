package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCardArrowRight24: ImageVector
    get() {
        if (_GiftCardArrowRight24 != null) {
            return _GiftCardArrowRight24!!
        }
        _GiftCardArrowRight24 = ImageVector.Builder(
            name = "GiftCardArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 4.5f)
                curveToRelative(0.36f, 0f, 0.7f, 0.07f, 1f, 0.2f)
                verticalLineTo(2f)
                close()
                moveTo(2f, 9.5f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6.44f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(6.94f, 9.5f)
                horizontalLineTo(2f)
                close()
                moveTo(9.5f, 17f)
                horizontalLineToRelative(1.52f)
                arcTo(6.5f, 6.5f, 0f, false, true, 22f, 12.81f)
                verticalLineTo(9.5f)
                horizontalLineTo(10.56f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(9.5f, 10.56f)
                verticalLineTo(17f)
                close()
                moveTo(22f, 8f)
                horizontalLineToRelative(-9.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.3f, -3.5f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.07f, -1f, 0.2f)
                verticalLineTo(2f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                close()
                moveTo(10.5f, 8f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                close()
                moveTo(8f, 8f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(15f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _GiftCardArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCardArrowRight24: ImageVector? = null
