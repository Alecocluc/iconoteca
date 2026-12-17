package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkSimpleBreak: ImageVector
    get() {
        if (_LinkSimpleBreak != null) {
            return _LinkSimpleBreak!!
        }
        _LinkSimpleBreak = ImageVector.Builder(
            name = "LinkSimpleBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.45f, 122.43f)
                lineToRelative(-30.08f, 30.06f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(30.08f, -30.07f)
                arcToRelative(36f, 36f, 0f, false, false, -50.93f, -50.92f)
                lineTo(120.48f, 84.59f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(60f, 60f, 0f, false, true, 84.87f, 84.88f)
                close()
                moveToRelative(-82.93f, 49f)
                lineToRelative(-30.07f, 30.08f)
                arcToRelative(36f, 36f, 0f, false, true, -50.92f, -50.93f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(37.55f, 133.58f)
                arcToRelative(60f, 60f, 0f, false, false, 84.88f, 84.87f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
            }
        }.build()
        return _LinkSimpleBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleBreak: ImageVector? = null
