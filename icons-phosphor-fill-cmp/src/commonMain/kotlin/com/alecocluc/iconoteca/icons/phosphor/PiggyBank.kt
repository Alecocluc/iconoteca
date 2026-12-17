package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PiggyBank: ImageVector
    get() {
        if (_PiggyBank != null) {
            return _PiggyBank!!
        }
        _PiggyBank = ImageVector.Builder(
            name = "PiggyBank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 88.08f)
                curveToRelative(-0.4f, -1f, -0.82f, -2f, -1.25f, -3f)
                arcToRelative(87.93f, 87.93f, 0f, false, false, -30.17f, -37f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(112f)
                arcToRelative(88.12f, 88.12f, 0f, false, false, -87.72f, 81f)
                arcTo(32f, 32f, 0f, false, false, 0f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, 8.57f, -14.16f)
                arcTo(87.69f, 87.69f, 0f, false, false, 46f, 178.22f)
                lineToRelative(12.56f, 35.16f)
                arcTo(16f, 16f, 0f, false, false, 73.64f, 224f)
                horizontalLineTo(86.36f)
                arcToRelative(16f, 16f, 0f, false, false, 15.07f, -10.62f)
                lineToRelative(1.92f, -5.38f)
                horizontalLineToRelative(57.3f)
                lineToRelative(1.92f, 5.38f)
                arcTo(16f, 16f, 0f, false, false, 177.64f, 224f)
                horizontalLineToRelative(12.72f)
                arcToRelative(16f, 16f, 0f, false, false, 15.07f, -10.62f)
                lineTo(221.64f, 168f)
                horizontalLineTo(224f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(112f)
                arcTo(24f, 24f, 0f, false, false, 226f, 88.08f)
                close()
                moveTo(152f, 72f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(28f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 180f, 128f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
