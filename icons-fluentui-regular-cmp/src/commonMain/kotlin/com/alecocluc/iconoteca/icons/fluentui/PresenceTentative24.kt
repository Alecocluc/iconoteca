package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceTentative24: ImageVector
    get() {
        if (_PresenceTentative24 != null) {
            return _PresenceTentative24!!
        }
        _PresenceTentative24 = ImageVector.Builder(
            name = "PresenceTentative24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.68f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 11.68f)
                lineTo(11.68f, 0f)
                close()
                moveTo(2.39f, 19.2f)
                curveToRelative(-0.75f, -1f, -1.34f, -2.12f, -1.75f, -3.32f)
                lineTo(15.88f, 0.64f)
                curveToRelative(1.2f, 0.41f, 2.31f, 1f, 3.3f, 1.75f)
                lineTo(2.4f, 19.2f)
                close()
                moveTo(23.36f, 8.11f)
                lineTo(8.12f, 23.36f)
                curveToRelative(-1.2f, -0.4f, -2.32f, -1f, -3.31f, -1.75f)
                lineToRelative(16.8f, -16.8f)
                curveToRelative(0.74f, 1f, 1.34f, 2.11f, 1.75f, 3.31f)
                close()
                moveToRelative(0.63f, 4.2f)
                lineTo(12.32f, 24f)
                arcTo(12f, 12f, 0f, false, false, 24f, 12.33f)
                close()
            }
        }.build()
        return _PresenceTentative24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceTentative24: ImageVector? = null
