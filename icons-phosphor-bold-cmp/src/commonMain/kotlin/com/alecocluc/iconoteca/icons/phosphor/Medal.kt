package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Medal: ImageVector
    get() {
        if (_Medal != null) {
            return _Medal!!
        }
        _Medal = ImageVector.Builder(
            name = "Medal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 96f)
                arcTo(92f, 92f, 0f, true, false, 68f, 165.69f)
                verticalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 17.37f, 10.73f)
                lineTo(128f, 229.42f)
                lineToRelative(42.64f, 21.31f)
                arcTo(12f, 12f, 0f, false, false, 188f, 240f)
                verticalLineTo(165.69f)
                arcTo(91.86f, 91.86f, 0f, false, false, 220f, 96f)
                close()
                moveTo(60f, 96f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, false, true, 60f, 96f)
                close()
                moveTo(164f, 220.59f)
                lineToRelative(-30.64f, -15.32f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(92f, 220.58f)
                verticalLineTo(180.66f)
                arcToRelative(92f, 92f, 0f, false, false, 72f, 0f)
                close()
                moveTo(128f, 148f)
                arcTo(52f, 52f, 0f, true, false, 76f, 96f)
                arcTo(52.06f, 52.06f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(0f, -80f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 68f)
                close()
            }
        }.build()
        return _Medal!!
    }

@Suppress("ObjectPropertyName")
private var _Medal: ImageVector? = null
