package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hand: ImageVector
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
                moveTo(188f, 44f)
                arcToRelative(32f, 32f, 0f, false, false, -8f, 1f)
                verticalLineTo(44f)
                arcToRelative(32f, 32f, 0f, false, false, -60.79f, -14f)
                arcTo(32f, 32f, 0f, false, false, 76f, 60f)
                verticalLineToRelative(50.83f)
                arcToRelative(32f, 32f, 0f, false, false, -52f, 36.7f)
                curveTo(55.82f, 214.6f, 75.35f, 244f, 128f, 244f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, -92f)
                verticalLineTo(76f)
                arcTo(32f, 32f, 0f, false, false, 188f, 44f)
                close()
                moveToRelative(8f, 108f)
                arcToRelative(68.08f, 68.08f, 0f, false, true, -68f, 68f)
                curveToRelative(-35.83f, 0f, -49.71f, -14f, -82.48f, -83.14f)
                curveToRelative(-0.14f, -0.29f, -0.29f, -0.58f, -0.45f, -0.86f)
                arcToRelative(8f, 8f, 0f, false, true, 13.85f, -8f)
                lineToRelative(0.21f, 0.35f)
                lineToRelative(18.68f, 30f)
                arcTo(12f, 12f, 0f, false, false, 100f, 152f)
                verticalLineTo(60f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Hand!!
    }

@Suppress("ObjectPropertyName")
private var _Hand: ImageVector? = null
