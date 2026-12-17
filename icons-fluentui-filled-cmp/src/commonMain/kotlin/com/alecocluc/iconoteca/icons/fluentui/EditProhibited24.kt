package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditProhibited24: ImageVector
    get() {
        if (_EditProhibited24 != null) {
            return _EditProhibited24!!
        }
        _EditProhibited24 = ImageVector.Builder(
            name = "EditProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-0.89f, 0.9f)
                lineTo(15f, 3.93f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveTo(13.93f, 5f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 7.76f, -7.76f)
                lineTo(19f, 10.06f)
                lineTo(13.94f, 5f)
                close()
                moveTo(22f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.26f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.7f, 2.25f, 0.7f)
                close()
                moveTo(9f, 20.06f)
                lineToRelative(-0.53f, -0.53f)
                close()
            }
        }.build()
        return _EditProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _EditProhibited24: ImageVector? = null
