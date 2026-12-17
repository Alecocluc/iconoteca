package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Unite: ImageVector
    get() {
        if (_Unite != null) {
            return _Unite!!
        }
        _Unite = ImageVector.Builder(
            name = "Unite",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 78f)
                arcTo(84f, 84f, 0f, true, false, 78f, 178f)
                arcTo(84f, 84f, 0f, true, false, 178f, 78f)
                close()
                moveToRelative(42f, 82f)
                arcToRelative(60.75f, 60.75f, 0f, false, true, -0.38f, 6.65f)
                lineToRelative(-44f, -44f)
                arcToRelative(83.31f, 83.31f, 0f, false, false, 4f, -19.34f)
                arcTo(60.09f, 60.09f, 0f, false, true, 220f, 160f)
                close()
                moveToRelative(-74f, -30.94f)
                lineTo(126.94f, 110f)
                arcToRelative(59.57f, 59.57f, 0f, false, true, 28.9f, -9.81f)
                arcTo(59.57f, 59.57f, 0f, false, true, 146f, 129.06f)
                close()
                moveTo(110f, 126.94f)
                lineTo(129.06f, 146f)
                arcToRelative(59.57f, 59.57f, 0f, false, true, -28.9f, 9.81f)
                arcTo(59.57f, 59.57f, 0f, false, true, 110f, 126.94f)
                close()
                moveToRelative(42.7f, -50.6f)
                arcToRelative(83.31f, 83.31f, 0f, false, false, -19.34f, 4f)
                lineToRelative(-44f, -44f)
                arcTo(60.75f, 60.75f, 0f, false, true, 96f, 36f)
                arcTo(60.09f, 60.09f, 0f, false, true, 152.67f, 76.34f)
                close()
                moveTo(64.19f, 45.16f)
                lineToRelative(46.73f, 46.73f)
                arcToRelative(85f, 85f, 0f, false, false, -19f, 19f)
                lineTo(45.16f, 64.19f)
                arcTo(60.45f, 60.45f, 0f, false, true, 64.19f, 45.16f)
                close()
                moveTo(36f, 96f)
                arcToRelative(60.75f, 60.75f, 0f, false, true, 0.38f, -6.65f)
                lineToRelative(44f, 44f)
                arcToRelative(83.31f, 83.31f, 0f, false, false, -4f, 19.34f)
                arcTo(60.09f, 60.09f, 0f, false, true, 36f, 96f)
                close()
                moveToRelative(67.33f, 83.66f)
                arcToRelative(83.31f, 83.31f, 0f, false, false, 19.34f, -4f)
                lineToRelative(44f, 44f)
                arcTo(60.75f, 60.75f, 0f, false, true, 160f, 220f)
                arcTo(60.09f, 60.09f, 0f, false, true, 103.33f, 179.66f)
                close()
                moveToRelative(88.48f, 31.18f)
                lineToRelative(-46.73f, -46.73f)
                arcToRelative(85f, 85f, 0f, false, false, 19f, -19f)
                lineToRelative(46.73f, 46.73f)
                arcTo(60.45f, 60.45f, 0f, false, true, 191.81f, 210.84f)
                close()
            }
        }.build()
        return _Unite!!
    }

@Suppress("ObjectPropertyName")
private var _Unite: ImageVector? = null
