package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceTentative10: ImageVector
    get() {
        if (_PresenceTentative10 != null) {
            return _PresenceTentative10!!
        }
        _PresenceTentative10 = ImageVector.Builder(
            name = "PresenceTentative10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.06f)
                arcTo(5f, 5f, 0f, false, true, 5.07f, 10f)
                lineTo(10f, 5.06f)
                close()
                moveToRelative(-0.28f, -1.72f)
                arcTo(4.99f, 4.99f, 0f, false, false, 9f, 2f)
                lineTo(2f, 9f)
                curveToRelative(0.4f, 0.3f, 0.85f, 0.55f, 1.34f, 0.72f)
                lineToRelative(6.38f, -6.38f)
                close()
                moveTo(1f, 7.99f)
                curveTo(0.7f, 7.6f, 0.45f, 7.14f, 0.28f, 6.66f)
                lineTo(6.66f, 0.28f)
                curveTo(7.14f, 0.45f, 7.6f, 0.7f, 8f, 1f)
                lineTo(1f, 8f)
                close()
                moveTo(4.94f, 0f)
                arcTo(5f, 5f, 0f, false, false, 0f, 4.94f)
                lineTo(4.94f, 0f)
                close()
            }
        }.build()
        return _PresenceTentative10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceTentative10: ImageVector? = null
