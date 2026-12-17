package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StarOfDavid: ImageVector
    get() {
        if (_StarOfDavid != null) {
            return _StarOfDavid!!
        }
        _StarOfDavid = ImageVector.Builder(
            name = "StarOfDavid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.82f, 128f)
                lineToRelative(28.6f, -50f)
                arcTo(12f, 12f, 0f, false, false, 224f, 60f)
                horizontalLineTo(167f)
                lineToRelative(-28.55f, -50f)
                arcTo(12f, 12f, 0f, false, false, 128f, 4f)
                horizontalLineToRelative(0f)
                arcToRelative(12f, 12f, 0f, false, false, -10.42f, 6.05f)
                lineTo(89f, 60f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 21.58f, 78f)
                lineToRelative(28.58f, 50f)
                lineTo(21.58f, 178f)
                arcTo(12f, 12f, 0f, false, false, 32f, 196f)
                horizontalLineTo(89f)
                lineToRelative(28.57f, 50f)
                arcToRelative(12f, 12f, 0f, false, false, 20.84f, 0f)
                lineTo(167f, 196f)
                horizontalLineToRelative(57f)
                arcToRelative(12f, 12f, 0f, false, false, 10.42f, -17.95f)
                close()
                moveToRelative(-2.5f, -44f)
                lineTo(192f, 103.81f)
                lineTo(180.68f, 84f)
                close()
                moveToRelative(-25.14f, 44f)
                lineTo(153f, 172f)
                horizontalLineToRelative(-50.1f)
                lineTo(77.81f, 128f)
                lineToRelative(25.13f, -44f)
                horizontalLineTo(153f)
                close()
                moveTo(128f, 40.18f)
                lineTo(139.33f, 60f)
                horizontalLineTo(116.66f)
                close()
                moveTo(52.68f, 84f)
                horizontalLineTo(75.29f)
                lineTo(64f, 103.82f)
                close()
                moveToRelative(0f, 87.92f)
                lineTo(64f, 152.18f)
                lineTo(75.29f, 172f)
                close()
                moveTo(128f, 215.82f)
                lineTo(116.66f, 196f)
                horizontalLineToRelative(22.67f)
                close()
                moveTo(180.68f, 172f)
                lineTo(192f, 152.19f)
                lineTo(203.32f, 172f)
                close()
            }
        }.build()
        return _StarOfDavid!!
    }

@Suppress("ObjectPropertyName")
private var _StarOfDavid: ImageVector? = null
