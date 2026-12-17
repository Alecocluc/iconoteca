package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditArrowBack24: ImageVector
    get() {
        if (_EditArrowBack24 != null) {
            return _EditArrowBack24!!
        }
        _EditArrowBack24 = ImageVector.Builder(
            name = "EditArrowBack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                lineTo(3.93f, 15f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -0.12f, -2f)
                lineTo(7.94f, 19f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.76f, 0.43f)
                lineToRelative(-3.42f, 0.8f)
                lineToRelative(0.82f, -3.4f)
                curveToRelative(0.06f, -0.3f, 0.21f, -0.56f, 0.42f, -0.77f)
                lineToRelative(10f, -10f)
                lineTo(17.94f, 9f)
                lineToRelative(-2.03f, 2.03f)
                arcToRelative(6.57f, 6.57f, 0f, false, true, 2f, 0.12f)
                lineToRelative(3.04f, -3.04f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, -5.06f)
                close()
                moveToRelative(4f, 1.06f)
                curveToRelative(0.8f, 0.81f, 0.8f, 2.13f, 0f, 2.94f)
                lineToRelative(-0.9f, 0.89f)
                lineTo(16.06f, 5f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 2.93f, 0f)
                close()
                moveTo(22f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6.65f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineToRelative(2.04f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-2.04f)
                lineToRelative(0.64f, -0.65f)
                close()
            }
        }.build()
        return _EditArrowBack24!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowBack24: ImageVector? = null
