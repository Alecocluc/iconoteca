package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceTentative20: ImageVector
    get() {
        if (_PresenceTentative20 != null) {
            return _PresenceTentative20!!
        }
        _PresenceTentative20 = ImageVector.Builder(
            name = "PresenceTentative20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.95f, 0.05f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -8.9f, 8.9f)
                lineToRelative(8.9f, -8.9f)
                close()
                moveTo(0.19f, 11.95f)
                lineTo(11.95f, 0.2f)
                curveToRelative(0.8f, 0.16f, 1.6f, 0.42f, 2.35f, 0.78f)
                lineTo(0.97f, 14.31f)
                arcToRelative(9.97f, 9.97f, 0f, false, true, -0.78f, -2.36f)
                close()
                moveToRelative(1.99f, 4.29f)
                arcToRelative(10.12f, 10.12f, 0f, false, false, 1.58f, 1.58f)
                lineTo(17.81f, 3.76f)
                arcToRelative(10.1f, 10.1f, 0f, false, false, -1.58f, -1.58f)
                lineTo(2.18f, 16.24f)
                close()
                moveTo(19.02f, 5.69f)
                lineTo(5.7f, 19.03f)
                curveToRelative(0.76f, 0.36f, 1.55f, 0.62f, 2.36f, 0.78f)
                lineTo(19.8f, 8.05f)
                curveToRelative(-0.16f, -0.8f, -0.42f, -1.6f, -0.79f, -2.36f)
                close()
                moveToRelative(0.92f, 5.37f)
                lineToRelative(-8.89f, 8.88f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 8.89f, -8.88f)
                close()
            }
        }.build()
        return _PresenceTentative20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceTentative20: ImageVector? = null
