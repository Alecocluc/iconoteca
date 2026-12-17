package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(66.56f, 91.07f)
                lineTo(22.25f, 128f)
                lineToRelative(44.31f, 36.93f)
                arcTo(4f, 4f, 0f, false, true, 64f, 172f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.56f, -0.93f)
                lineToRelative(-48f, -40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -6.14f)
                lineToRelative(48f, -40f)
                arcToRelative(4f, 4f, 0f, false, true, 5.12f, 6.14f)
                close()
                moveToRelative(176f, 33.86f)
                lineToRelative(-48f, -40f)
                arcToRelative(4f, 4f, 0f, true, false, -5.12f, 6.14f)
                lineTo(233.75f, 128f)
                lineToRelative(-44.31f, 36.93f)
                arcToRelative(4f, 4f, 0f, true, false, 5.12f, 6.14f)
                lineToRelative(48f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.14f)
                close()
                moveTo(161.37f, 36.24f)
                arcToRelative(4f, 4f, 0f, false, false, -5.13f, 2.39f)
                lineToRelative(-64f, 176f)
                arcToRelative(4f, 4f, 0f, false, false, 2.39f, 5.13f)
                arcTo(4.12f, 4.12f, 0f, false, false, 96f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 3.76f, -2.63f)
                lineToRelative(64f, -176f)
                arcTo(4f, 4f, 0f, false, false, 161.37f, 36.24f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
