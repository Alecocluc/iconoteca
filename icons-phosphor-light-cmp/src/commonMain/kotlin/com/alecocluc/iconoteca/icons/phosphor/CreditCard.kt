package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CreditCard: ImageVector
    get() {
        if (_CreditCard != null) {
            return _CreditCard!!
        }
        _CreditCard = ImageVector.Builder(
            name = "CreditCard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveTo(32f, 62f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(90f)
                horizontalLineTo(30f)
                verticalLineTo(64f)
                arcTo(2f, 2f, 0f, false, true, 32f, 62f)
                close()
                moveTo(224f, 194f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(102f)
                horizontalLineTo(226f)
                verticalLineToRelative(90f)
                arcTo(2f, 2f, 0f, false, true, 224f, 194f)
                close()
                moveToRelative(-18f, -26f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 206f, 168f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, true, 142f, 168f)
                close()
            }
        }.build()
        return _CreditCard!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCard: ImageVector? = null
