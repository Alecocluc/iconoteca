package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceTentative12: ImageVector
    get() {
        if (_PresenceTentative12 != null) {
            return _PresenceTentative12!!
        }
        _PresenceTentative12 = ImageVector.Builder(
            name = "PresenceTentative12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.06f)
                arcTo(6f, 6f, 0f, false, true, 6.06f, 12f)
                lineTo(12f, 6.06f)
                close()
                moveToRelative(-0.35f, -2.09f)
                curveToRelative(-0.2f, -0.56f, -0.49f, -1.1f, -0.84f, -1.56f)
                lineToRelative(-8.4f, 8.4f)
                curveToRelative(0.47f, 0.35f, 1f, 0.64f, 1.56f, 0.84f)
                lineToRelative(7.68f, -7.68f)
                close()
                moveTo(1.19f, 9.6f)
                curveToRelative(-0.35f, -0.47f, -0.64f, -1f, -0.84f, -1.56f)
                lineTo(8.03f, 0.35f)
                curveToRelative(0.56f, 0.2f, 1.09f, 0.49f, 1.56f, 0.84f)
                lineToRelative(-8.4f, 8.4f)
                close()
                moveTo(5.94f, 0f)
                arcTo(6f, 6f, 0f, false, false, 0f, 5.94f)
                lineTo(5.94f, 0f)
                close()
            }
        }.build()
        return _PresenceTentative12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceTentative12: ImageVector? = null
