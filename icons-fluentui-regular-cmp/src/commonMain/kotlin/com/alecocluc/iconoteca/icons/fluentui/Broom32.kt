package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Broom32: ImageVector
    get() {
        if (_Broom32 != null) {
            return _Broom32!!
        }
        _Broom32 = ImageVector.Builder(
            name = "Broom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-9.35f, 9.33f)
                arcToRelative(7.36f, 7.36f, 0f, false, false, -9.64f, 0.75f)
                lineToRelative(-1.37f, 1.28f)
                lineToRelative(-5.35f, 2.43f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, 1.62f)
                lineToRelative(12f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 1.62f, -0.3f)
                lineToRelative(2.43f, -5.33f)
                lineToRelative(1.37f, -1.37f)
                arcToRelative(7.34f, 7.34f, 0f, false, false, 0.66f, -9.66f)
                lineTo(29.7f, 3.7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(8.29f, 15.7f)
                lineToRelative(8.02f, 8.02f)
                lineToRelative(-1.61f, 3.55f)
                lineToRelative(-9.96f, -9.96f)
                lineToRelative(3.55f, -1.61f)
                close()
                moveToRelative(9.22f, 6.39f)
                lineToRelative(-7.56f, -7.57f)
                lineToRelative(0.74f, -0.69f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(5.34f, 5.34f, 0f, true, true, 7.58f, 7.48f)
                lineToRelative(-0.79f, 0.8f)
                close()
            }
        }.build()
        return _Broom32!!
    }

@Suppress("ObjectPropertyName")
private var _Broom32: ImageVector? = null
