package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CircleDashed: ImageVector
    get() {
        if (_CircleDashed != null) {
            return _CircleDashed!!
        }
        _CircleDashed = ImageVector.Builder(
            name = "CircleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96.26f, 37f)
                arcTo(8f, 8f, 0f, false, true, 102f, 27.29f)
                arcToRelative(104.11f, 104.11f, 0f, false, true, 52f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -2f, 15.75f)
                arcToRelative(8.15f, 8.15f, 0f, false, true, -2f, -0.26f)
                arcToRelative(88.09f, 88.09f, 0f, false, false, -44f, 0f)
                arcTo(8f, 8f, 0f, false, true, 96.26f, 37f)
                close()
                moveTo(53.79f, 55.14f)
                arcToRelative(104f, 104f, 0f, false, false, -26f, 45f)
                arcToRelative(8f, 8f, 0f, true, false, 15.42f, 4.26f)
                arcToRelative(87.91f, 87.91f, 0f, false, true, 22f, -38.08f)
                arcTo(8f, 8f, 0f, false, false, 53.79f, 55.14f)
                close()
                moveTo(43.21f, 151.55f)
                arcToRelative(8f, 8f, 0f, true, false, -15.42f, 4.28f)
                arcToRelative(104f, 104f, 0f, false, false, 26f, 45f)
                arcToRelative(8f, 8f, 0f, true, false, 11.41f, -11.21f)
                arcTo(88.14f, 88.14f, 0f, false, true, 43.21f, 151.55f)
                close()
                moveTo(150f, 213.22f)
                arcToRelative(88f, 88f, 0f, false, true, -44f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -4f, 15.49f)
                arcToRelative(104.11f, 104.11f, 0f, false, false, 52f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -4f, -15.49f)
                close()
                moveTo(222.65f, 146f)
                arcToRelative(8f, 8f, 0f, false, false, -9.85f, 5.57f)
                arcToRelative(87.88f, 87.88f, 0f, false, true, -22f, 38.09f)
                arcToRelative(8f, 8f, 0f, true, false, 11.42f, 11.21f)
                arcToRelative(104.05f, 104.05f, 0f, false, false, 26f, -45f)
                arcTo(8f, 8f, 0f, false, false, 222.65f, 146f)
                close()
                moveToRelative(-9.86f, -41.54f)
                arcToRelative(8f, 8f, 0f, false, false, 15.42f, -4.28f)
                arcToRelative(104f, 104f, 0f, false, false, -26f, -45f)
                arcToRelative(8f, 8f, 0f, true, false, -11.41f, 11.21f)
                arcTo(88.14f, 88.14f, 0f, false, true, 212.79f, 104.45f)
                close()
            }
        }.build()
        return _CircleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDashed: ImageVector? = null
