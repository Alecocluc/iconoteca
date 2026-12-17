package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136.37f, 187.53f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-5.94f, 5.94f)
                arcToRelative(60f, 60f, 0f, false, true, -84.88f, -84.88f)
                lineToRelative(24.12f, -24.11f)
                arcTo(60f, 60f, 0f, false, true, 152f, 99f)
                arcTo(12f, 12f, 0f, true, true, 136f, 117f)
                arcToRelative(36f, 36f, 0f, false, false, -49.37f, 1.47f)
                lineTo(62.53f, 142.55f)
                arcToRelative(36f, 36f, 0f, false, false, 50.92f, 50.92f)
                lineToRelative(5.94f, -5.94f)
                arcTo(12f, 12f, 0f, false, true, 136.37f, 187.53f)
                close()
                moveToRelative(74.08f, -142f)
                arcToRelative(60.09f, 60.09f, 0f, false, false, -84.88f, 0f)
                lineToRelative(-5.94f, 5.94f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(5.94f, -5.94f)
                arcToRelative(36f, 36f, 0f, false, true, 50.92f, 50.92f)
                lineToRelative(-24.11f, 24.12f)
                arcTo(36f, 36f, 0f, false, true, 120f, 139f)
                arcTo(12f, 12f, 0f, true, false, 104f, 157f)
                arcToRelative(60f, 60f, 0f, false, false, 82.3f, -2.43f)
                lineToRelative(24.12f, -24.11f)
                arcTo(60.09f, 60.09f, 0f, false, false, 210.45f, 45.55f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
