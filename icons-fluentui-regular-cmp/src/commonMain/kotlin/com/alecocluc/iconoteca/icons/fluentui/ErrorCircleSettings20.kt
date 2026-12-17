package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ErrorCircleSettings20: ImageVector
    get() {
        if (_ErrorCircleSettings20 != null) {
            return _ErrorCircleSettings20!!
        }
        _ErrorCircleSettings20 = ImageVector.Builder(
            name = "ErrorCircleSettings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -7.41f, 7.98f)
                arcToRelative(5.46f, 5.46f, 0f, false, true, -0.38f, -0.98f)
                horizontalLineTo(10f)
                arcToRelative(7f, 7f, 0f, true, true, 7f, -6.8f)
                curveToRelative(0.34f, 0.1f, 0.67f, 0.23f, 0.98f, 0.39f)
                lineTo(18f, 10f)
                close()
                moveToRelative(-7.34f, 2.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.44f, 1.08f)
                curveToRelative(0.1f, -0.38f, 0.25f, -0.74f, 0.44f, -1.08f)
                close()
                moveToRelative(-0.17f, -6.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.99f, 0.09f)
                verticalLineToRelative(4.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineTo(6.41f)
                close()
                moveToRelative(1.15f, 8.51f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.48f)
                lineToRelative(-0.16f, -0.55f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.37f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.36f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.33f, -0.35f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.32f, 0.84f, 0.52f)
                lineToRelative(-0.13f, 0.42f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, 1.01f)
                lineToRelative(-0.45f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 2.48f)
                lineToRelative(0.15f, 0.55f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.37f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.35f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.35f, -0.09f)
                arcToRelative(4.71f, 4.71f, 0f, false, true, 0f, -1.01f)
                lineToRelative(0.46f, -0.12f)
                close()
                moveToRelative(4.86f, 0.58f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _ErrorCircleSettings20!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircleSettings20: ImageVector? = null
