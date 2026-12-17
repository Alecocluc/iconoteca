package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCardAdd20: ImageVector
    get() {
        if (_GiftCardAdd20 != null) {
            return _GiftCardAdd20!!
        }
        _GiftCardAdd20 = ImageVector.Builder(
            name = "GiftCardAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 4.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.27f)
                arcTo(2f, 2f, 0f, false, true, 7f, 4.27f)
                verticalLineTo(2f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(3.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 14f)
                horizontalLineTo(7f)
                verticalLineTo(8.7f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 8f)
                horizontalLineTo(2f)
                close()
                moveToRelative(7.02f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(8.7f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.71f, 8f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.26f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.02f, 14f)
                close()
                moveTo(18f, 7f)
                horizontalLineToRelative(-7.27f)
                arcTo(2f, 2f, 0f, false, false, 8f, 4.27f)
                verticalLineTo(2f)
                horizontalLineToRelative(7.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 4.75f)
                verticalLineTo(7f)
                close()
                moveTo(8f, 6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                close()
                moveTo(7f, 7f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(12f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _GiftCardAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCardAdd20: ImageVector? = null
