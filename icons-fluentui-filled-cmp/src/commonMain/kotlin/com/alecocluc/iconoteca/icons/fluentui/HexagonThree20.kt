package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HexagonThree20: ImageVector
    get() {
        if (_HexagonThree20 != null) {
            return _HexagonThree20!!
        }
        _HexagonThree20 = ImageVector.Builder(
            name = "HexagonThree20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 2.13f)
                curveToRelative(0.23f, -0.4f, 0.64f, -0.63f, 1.09f, -0.63f)
                horizontalLineTo(8f)
                curveToRelative(0.44f, 0f, 0.86f, 0.24f, 1.08f, 0.63f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.38f, 0.23f, 0.86f, 0f, 1.24f)
                lineTo(9.1f, 8.87f)
                curveToRelative(-0.22f, 0.4f, -0.64f, 0.63f, -1.08f, 0.63f)
                horizontalLineTo(4.84f)
                curveToRelative(-0.45f, 0f, -0.86f, -0.24f, -1.09f, -0.63f)
                lineTo(2.17f, 6.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.24f)
                lineToRelative(1.58f, -2.75f)
                close()
                moveTo(12.6f, 6f)
                curveToRelative(-0.45f, 0f, -0.86f, 0.24f, -1.09f, 0.63f)
                lineTo(9.93f, 9.38f)
                curveToRelative(-0.22f, 0.38f, -0.22f, 0.86f, 0f, 1.24f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.4f, 0.64f, 0.63f, 1.09f, 0.63f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.44f, 0f, 0.86f, -0.24f, 1.08f, -0.63f)
                lineToRelative(1.58f, -2.75f)
                curveToRelative(0.23f, -0.38f, 0.23f, -0.86f, 0f, -1.24f)
                lineToRelative(-1.58f, -2.75f)
                arcTo(1.25f, 1.25f, 0f, false, false, 15.77f, 6f)
                horizontalLineTo(12.6f)
                close()
                moveToRelative(-8.85f, 5.13f)
                curveToRelative(0.23f, -0.4f, 0.64f, -0.63f, 1.09f, -0.63f)
                horizontalLineTo(8f)
                curveToRelative(0.44f, 0f, 0.86f, 0.24f, 1.08f, 0.63f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.38f, 0.23f, 0.86f, 0f, 1.24f)
                lineTo(9.1f, 17.87f)
                curveToRelative(-0.22f, 0.4f, -0.64f, 0.63f, -1.08f, 0.63f)
                horizontalLineTo(4.84f)
                curveToRelative(-0.45f, 0f, -0.86f, -0.24f, -1.09f, -0.63f)
                lineToRelative(-1.58f, -2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.24f)
                lineToRelative(1.58f, -2.75f)
                close()
            }
        }.build()
        return _HexagonThree20!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonThree20: ImageVector? = null
