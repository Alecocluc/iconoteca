package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneOff28: ImageVector
    get() {
        if (_MegaphoneOff28 != null) {
            return _MegaphoneOff28!!
        }
        _MegaphoneOff28 = ImageVector.Builder(
            name = "MegaphoneOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(5.4f, 5.4f)
                lineToRelative(-3.57f, 0.95f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 12.29f)
                verticalLineToRelative(3.42f)
                curveToRelative(0f, 1.25f, 0.84f, 2.34f, 2.05f, 2.66f)
                lineToRelative(2.95f, 0.79f)
                verticalLineToRelative(0.34f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 8.56f, 1.94f)
                lineToRelative(6.57f, 1.75f)
                lineToRelative(2.59f, 2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(16.74f, 18.86f)
                lineTo(4.43f, 16.92f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.93f, -1.2f)
                verticalLineToRelative(-3.43f)
                curveToRelative(0f, -0.57f, 0.39f, -1.07f, 0.93f, -1.21f)
                lineTo(8.84f, 9.9f)
                lineToRelative(11.18f, 11.18f)
                close()
                moveToRelative(-5.95f, -0.04f)
                arcToRelative(3f, 3f, 0f, false, true, -5.57f, -1.48f)
                lineToRelative(5.57f, 1.48f)
                close()
                moveToRelative(-3.1f, -13.26f)
                lineToRelative(1.22f, 1.23f)
                lineToRelative(10.74f, -2.86f)
                curveToRelative(0.8f, -0.22f, 1.57f, 0.38f, 1.57f, 1.2f)
                verticalLineToRelative(13.3f)
                curveToRelative(0f, 0.2f, -0.04f, 0.38f, -0.12f, 0.54f)
                lineToRelative(1.08f, 1.1f)
                curveToRelative(0.34f, -0.46f, 0.54f, -1.02f, 0.54f, -1.64f)
                verticalLineTo(7.35f)
                curveToRelative(0f, -1.8f, -1.71f, -3.12f, -3.46f, -2.65f)
                lineTo(10.97f, 7.78f)
                close()
            }
        }.build()
        return _MegaphoneOff28!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff28: ImageVector? = null
