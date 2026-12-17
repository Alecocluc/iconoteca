package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonVoice20: ImageVector
    get() {
        if (_PersonVoice20 != null) {
            return _PersonVoice20!!
        }
        _PersonVoice20 = ImageVector.Builder(
            name = "PersonVoice20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.13f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.2f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, 0f, 9.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.88f, -0.48f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 0f, -8.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, -0.68f)
                close()
                moveToRelative(-2.32f, 1.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, 0.27f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 0f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.39f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, 0f, -4.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.27f, -0.66f)
                close()
                moveTo(5f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(2f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 1.7f, -0.83f, 2.97f, -2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, true, 9f, 18f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 9f, 17f)
                curveToRelative(1.74f, 0f, 3.26f, -0.36f, 4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, false, 15f, 13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _PersonVoice20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice20: ImageVector? = null
