package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Hand: ImageVector
    get() {
        if (_Hand != null) {
            return _Hand!!
        }
        _Hand = ImageVector.Builder(
            name = "Hand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 50f)
                arcToRelative(25.8f, 25.8f, 0f, false, false, -14f, 4.11f)
                verticalLineTo(44f)
                arcToRelative(26f, 26f, 0f, false, false, -51.41f, -5.51f)
                arcTo(26f, 26f, 0f, false, false, 82f, 60f)
                verticalLineToRelative(71f)
                lineToRelative(-7.53f, -12.1f)
                arcToRelative(26f, 26f, 0f, false, false, -45.11f, 25.87f)
                curveTo(60.76f, 211f, 78.51f, 238f, 128f, 238f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, 86f, -86f)
                verticalLineTo(76f)
                arcTo(26f, 26f, 0f, false, false, 188f, 50f)
                close()
                moveToRelative(14f, 102f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, 74f)
                curveToRelative(-21f, 0f, -34.51f, -5.05f, -46.75f, -17.45f)
                curveTo(67.81f, 195f, 55.54f, 172f, 40.1f, 139.43f)
                lineToRelative(-0.23f, -0.43f)
                arcToRelative(14f, 14f, 0f, false, true, 24.25f, -14f)
                lineToRelative(0.1f, 0.17f)
                lineToRelative(18.68f, 30f)
                arcTo(6f, 6f, 0f, false, false, 94f, 152f)
                verticalLineTo(60f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(44f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(76f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
        }.build()
        return _Hand!!
    }

@Suppress("ObjectPropertyName")
private var _Hand: ImageVector? = null
