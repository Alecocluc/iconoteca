package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarProhibited16: ImageVector
    get() {
        if (_StarProhibited16 != null) {
            return _StarProhibited16!!
        }
        _StarProhibited16 = ImageVector.Builder(
            name = "StarProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.6f, 0f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineToRelative(0.92f, -0.48f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -0.46f, -0.89f)
                lineToRelative(-0.74f, 0.39f)
                lineToRelative(0.35f, -2.02f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 0.14f, -1.76f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.19f, -0.26f)
                lineToRelative(-2.35f, -2.3f)
                lineToRelative(3.25f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.68f, -0.5f)
                lineTo(8f, 2.73f)
                lineToRelative(1.2f, 2.42f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1.04f, -0.14f)
                lineTo(8.81f, 2.1f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _StarProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _StarProhibited16: ImageVector? = null
