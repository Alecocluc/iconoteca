package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FinnTheHuman: ImageVector
    get() {
        if (_FinnTheHuman != null) {
            return _FinnTheHuman!!
        }
        _FinnTheHuman = ImageVector.Builder(
            name = "FinnTheHuman",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 98f)
                horizontalLineTo(88f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, 38f)
                verticalLineToRelative(8f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                horizontalLineToRelative(80f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineToRelative(-8f)
                arcTo(38f, 38f, 0f, false, false, 168f, 98f)
                close()
                moveToRelative(26f, 46f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(88f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, -26f)
                verticalLineToRelative(-8f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, -26f)
                horizontalLineToRelative(80f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                close()
                moveTo(208f, 34f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, -29.4f, 24f)
                horizontalLineTo(77.4f)
                arcTo(30f, 30f, 0f, false, false, 18f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, 70f, 70f)
                horizontalLineToRelative(80f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, 70f, -70f)
                verticalLineTo(64f)
                arcTo(30f, 30f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(18f, 110f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, 58f)
                horizontalLineTo(88f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, -58f)
                verticalLineTo(64f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                close()
                moveToRelative(-124f, -4f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 102f, 140f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 140f)
                close()
            }
        }.build()
        return _FinnTheHuman!!
    }

@Suppress("ObjectPropertyName")
private var _FinnTheHuman: ImageVector? = null
