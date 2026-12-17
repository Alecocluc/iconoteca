package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pipecat: ImageVector
    get() {
        if (_Pipecat != null) {
            return _Pipecat!!
        }
        _Pipecat = ImageVector.Builder(
            name = "Pipecat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.309f, 5.116f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, 0.958f, 0.24f)
                lineTo(7.369f, 8.89f)
                horizontalLineToRelative(9.262f)
                lineToRelative(3.102f, -3.536f)
                arcToRelative(0.867f, 0.867f, 0f, false, true, 1.52f, 0.573f)
                verticalLineToRelative(7.807f)
                horizontalLineTo(24f)
                verticalLineToRelative(1.735f)
                horizontalLineToRelative(-4.482f)
                verticalLineTo(8.232f)
                lineToRelative(-1.842f, 2.099f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, -0.652f, 0.295f)
                horizontalLineTo(6.976f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, -0.652f, -0.295f)
                lineToRelative(-1.842f, -2.1f)
                verticalLineToRelative(7.239f)
                horizontalLineTo(0f)
                verticalLineToRelative(-1.735f)
                horizontalLineToRelative(2.747f)
                verticalLineTo(5.928f)
                curveToRelative(0f, -0.362f, 0.224f, -0.685f, 0.562f, -0.812f)
                moveToRelative(16.209f, 12.089f)
                horizontalLineTo(24f)
                verticalLineToRelative(1.735f)
                horizontalLineToRelative(-4.482f)
                close()
                moveTo(0f, 17.205f)
                horizontalLineToRelative(4.482f)
                verticalLineToRelative(1.735f)
                horizontalLineTo(0f)
                close()
                moveToRelative(9.253f, -2.892f)
                arcToRelative(1.157f, 1.157f, 0f, true, true, -2.314f, 0f)
                arcToRelative(1.157f, 1.157f, 0f, false, true, 2.314f, 0f)
                moveToRelative(7.807f, 0f)
                arcToRelative(1.157f, 1.157f, 0f, true, true, -2.313f, 0f)
                arcToRelative(1.157f, 1.157f, 0f, false, true, 2.313f, 0f)
            }
        }.build()
        return _Pipecat!!
    }

@Suppress("ObjectPropertyName")
private var _Pipecat: ImageVector? = null
