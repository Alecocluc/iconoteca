package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RadioButton: ImageVector
    get() {
        if (_RadioButton != null) {
            return _RadioButton!!
        }
        _RadioButton = ImageVector.Builder(
            name = "RadioButton",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 128f)
                arcToRelative(56f, 56f, 0f, true, true, -56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 184f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(0f, -152f)
                arcToRelative(64f, 64f, 0f, true, false, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, false, 128f, 64f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 128f, 176f)
                close()
            }
        }.build()
        return _RadioButton!!
    }

@Suppress("ObjectPropertyName")
private var _RadioButton: ImageVector? = null
