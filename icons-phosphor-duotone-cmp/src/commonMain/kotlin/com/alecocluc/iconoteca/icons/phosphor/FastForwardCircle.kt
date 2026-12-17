package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FastForwardCircle: ImageVector
    get() {
        if (_FastForwardCircle != null) {
            return _FastForwardCircle!!
        }
        _FastForwardCircle = ImageVector.Builder(
            name = "FastForwardCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveTo(80f, 160f)
                verticalLineTo(96f)
                lineToRelative(48f, 32f)
                close()
                moveToRelative(64f, 0f)
                verticalLineTo(96f)
                lineToRelative(48f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(4.44f, -94.66f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 72f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(88f, 145.05f)
                verticalLineTo(111f)
                lineToRelative(25.58f, 17f)
                close()
                moveToRelative(108.44f, -23.71f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 136f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(152f, 145.05f)
                verticalLineTo(111f)
                lineToRelative(25.58f, 17f)
                close()
            }
        }.build()
        return _FastForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FastForwardCircle: ImageVector? = null
