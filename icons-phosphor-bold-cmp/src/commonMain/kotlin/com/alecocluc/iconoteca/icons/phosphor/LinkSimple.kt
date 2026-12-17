package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkSimple: ImageVector
    get() {
        if (_LinkSimple != null) {
            return _LinkSimple!!
        }
        _LinkSimple = ImageVector.Builder(
            name = "LinkSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87.5f, 151.52f)
                lineToRelative(64f, -64f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-64f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                close()
                moveToRelative(131f, -114f)
                arcToRelative(60.08f, 60.08f, 0f, false, false, -84.87f, 0f)
                lineTo(103.51f, 67.61f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(36f, 36f, 0f, false, true, 50.93f, 50.92f)
                lineTo(171.4f, 135.52f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineToRelative(30.08f, -30.06f)
                arcTo(60.09f, 60.09f, 0f, false, false, 218.45f, 37.55f)
                close()
                moveTo(135.52f, 171.4f)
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
        return _LinkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimple: ImageVector? = null
