package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneLoud32: ImageVector
    get() {
        if (_MegaphoneLoud32 != null) {
            return _MegaphoneLoud32!!
        }
        _MegaphoneLoud32 = ImageVector.Builder(
            name = "MegaphoneLoud32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.04f, 4.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1.92f, 0.55f)
                lineToRelative(0.83f, -2.88f)
                arcToRelative(1f, 1f, 0f, true, false, -1.92f, -0.55f)
                lineToRelative(-0.83f, 2.88f)
                close()
                moveTo(28.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveTo(26f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(11.96f, 5.66f)
                arcToRelative(3f, 3f, 0f, false, true, 4.8f, -0.78f)
                lineToRelative(10.36f, 10.36f)
                arcToRelative(3f, 3f, 0f, false, true, -0.78f, 4.8f)
                lineToRelative(-4.75f, 2.38f)
                arcTo(5.48f, 5.48f, 0f, false, true, 16.5f, 30f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -4.72f, -2.68f)
                lineToRelative(-2.72f, 1.36f)
                arcToRelative(3f, 3f, 0f, false, true, -3.46f, -0.56f)
                lineTo(3.88f, 26.4f)
                arcToRelative(3f, 3f, 0f, false, true, -0.56f, -3.46f)
                lineToRelative(8.64f, -17.28f)
                close()
                moveToRelative(1.62f, 20.77f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 6.21f, -3.11f)
                lineToRelative(-6.21f, 3.1f)
                close()
                moveToRelative(1.77f, -20.14f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, 0.26f)
                lineTo(5.1f, 23.83f)
                arcTo(1f, 1f, 0f, false, false, 5.29f, 25f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.16f, 0.18f)
                lineToRelative(17.28f, -8.64f)
                arcToRelative(1f, 1f, 0f, false, false, 0.26f, -1.6f)
                lineTo(15.35f, 6.3f)
                close()
            }
        }.build()
        return _MegaphoneLoud32!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud32: ImageVector? = null
