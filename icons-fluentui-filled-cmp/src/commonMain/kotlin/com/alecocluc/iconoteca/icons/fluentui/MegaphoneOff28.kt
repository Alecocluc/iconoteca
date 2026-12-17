package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneOff28: ImageVector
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
                lineToRelative(6.57f, 1.76f)
                lineToRelative(2.59f, 2.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(8.5f, 19.56f)
                lineToRelative(5.57f, 1.48f)
                arcToRelative(3f, 3f, 0f, false, true, -5.57f, -1.48f)
                close()
                moveToRelative(2.47f, -11.78f)
                lineToRelative(14.5f, 14.5f)
                curveToRelative(0.33f, -0.45f, 0.53f, -1.01f, 0.53f, -1.63f)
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
