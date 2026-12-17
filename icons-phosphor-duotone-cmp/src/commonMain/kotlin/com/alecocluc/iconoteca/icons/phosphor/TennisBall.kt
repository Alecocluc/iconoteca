package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TennisBall: ImageVector
    get() {
        if (_TennisBall != null) {
            return _TennisBall!!
        }
        _TennisBall = ImageVector.Builder(
            name = "TennisBall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(60.12f, 60.09f)
                arcTo(95.74f, 95.74f, 0f, false, true, 127.83f, 32f)
                horizontalLineToRelative(0f)
                arcTo(95.94f, 95.94f, 0f, false, true, 32f, 127.75f)
                arcTo(95.64f, 95.64f, 0f, false, true, 60.12f, 60.09f)
                close()
                moveTo(32f, 127.92f)
                verticalLineToRelative(-0.17f)
                horizontalLineToRelative(0f)
                close()
                moveToRelative(124.28f, 28.26f)
                arcToRelative(95.54f, 95.54f, 0f, false, false, -28.11f, 67.65f)
                arcTo(96f, 96f, 0f, false, false, 224f, 128.08f)
                horizontalLineToRelative(0f)
                arcTo(95.79f, 95.79f, 0f, false, false, 156.28f, 156.18f)
                close()
                moveTo(128.17f, 224f)
                verticalLineToRelative(-0.17f)
                horizontalLineToRelative(0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.57f, 54.46f)
                arcToRelative(104f, 104f, 0f, true, false, 0f, 147.08f)
                arcTo(103.4f, 103.4f, 0f, false, false, 201.57f, 54.46f)
                close()
                moveTo(65.75f, 65.77f)
                arcToRelative(87.63f, 87.63f, 0f, false, true, 53.66f, -25.31f)
                arcTo(87.31f, 87.31f, 0f, false, true, 94f, 94.06f)
                arcToRelative(87.42f, 87.42f, 0f, false, true, -53.62f, 25.35f)
                arcTo(87.58f, 87.58f, 0f, false, true, 65.75f, 65.77f)
                close()
                moveTo(40.33f, 135.48f)
                arcToRelative(103.29f, 103.29f, 0f, false, false, 65f, -30.11f)
                arcToRelative(103.24f, 103.24f, 0f, false, false, 30.13f, -65f)
                arcToRelative(87.78f, 87.78f, 0f, false, true, 80.18f, 80.14f)
                arcToRelative(104f, 104f, 0f, false, false, -95.16f, 95.1f)
                arcToRelative(87.78f, 87.78f, 0f, false, true, -80.18f, -80.14f)
                close()
                moveToRelative(149.92f, 54.75f)
                arcToRelative(87.69f, 87.69f, 0f, false, true, -53.66f, 25.31f)
                arcToRelative(88f, 88f, 0f, false, true, 79f, -78.95f)
                arcTo(87.58f, 87.58f, 0f, false, true, 190.25f, 190.23f)
                close()
            }
        }.build()
        return _TennisBall!!
    }

@Suppress("ObjectPropertyName")
private var _TennisBall: ImageVector? = null
