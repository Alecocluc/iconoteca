package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceTentative16: ImageVector
    get() {
        if (_PresenceTentative16 != null) {
            return _PresenceTentative16!!
        }
        _PresenceTentative16 = ImageVector.Builder(
            name = "PresenceTentative16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8.1f)
                arcTo(8f, 8f, 0f, false, true, 8.1f, 16f)
                lineTo(16f, 8.1f)
                close()
                moveToRelative(-0.46f, -2.77f)
                arcTo(7.98f, 7.98f, 0f, false, false, 14.4f, 3.2f)
                lineTo(3.2f, 14.41f)
                curveToRelative(0.64f, 0.48f, 1.36f, 0.86f, 2.12f, 1.13f)
                lineTo(15.54f, 5.33f)
                close()
                moveTo(1.59f, 12.8f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, -1.14f, -2.12f)
                lineTo(10.67f, 0.46f)
                curveToRelative(0.77f, 0.27f, 1.48f, 0.66f, 2.12f, 1.14f)
                lineTo(1.6f, 12.8f)
                close()
                moveTo(7.91f, 0f)
                arcTo(8f, 8f, 0f, false, false, -0.01f, 7.91f)
                lineTo(7.91f, 0f)
                close()
            }
        }.build()
        return _PresenceTentative16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceTentative16: ImageVector? = null
