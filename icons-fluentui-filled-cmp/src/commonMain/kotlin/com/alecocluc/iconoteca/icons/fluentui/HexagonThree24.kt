package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HexagonThree24: ImageVector
    get() {
        if (_HexagonThree24 != null) {
            return _HexagonThree24!!
        }
        _HexagonThree24 = ImageVector.Builder(
            name = "HexagonThree24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.34f, 2f)
                curveToRelative(-0.62f, 0f, -1.2f, 0.33f, -1.51f, 0.88f)
                lineToRelative(-1.6f, 2.75f)
                curveToRelative(-0.3f, 0.54f, -0.3f, 1.2f, 0f, 1.75f)
                lineToRelative(1.6f, 2.75f)
                curveToRelative(0.31f, 0.54f, 0.89f, 0.87f, 1.51f, 0.87f)
                horizontalLineToRelative(3.18f)
                curveToRelative(0.62f, 0f, 1.2f, -0.33f, 1.51f, -0.88f)
                lineToRelative(1.6f, -2.74f)
                curveToRelative(0.3f, -0.55f, 0.3f, -1.21f, 0f, -1.75f)
                lineToRelative(-1.6f, -2.75f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.52f, 2f)
                horizontalLineTo(6.34f)
                close()
                moveTo(4.83f, 13.88f)
                curveToRelative(0.31f, -0.55f, 0.89f, -0.88f, 1.51f, -0.88f)
                horizontalLineToRelative(3.18f)
                curveToRelative(0.62f, 0f, 1.2f, 0.33f, 1.51f, 0.88f)
                lineToRelative(1.6f, 2.74f)
                curveToRelative(0.3f, 0.55f, 0.3f, 1.21f, 0f, 1.75f)
                lineToRelative(-1.6f, 2.75f)
                curveToRelative(-0.3f, 0.55f, -0.89f, 0.88f, -1.51f, 0.88f)
                horizontalLineTo(6.34f)
                curveToRelative(-0.62f, 0f, -1.2f, -0.33f, -1.51f, -0.88f)
                lineToRelative(-1.6f, -2.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -1.75f)
                lineToRelative(1.6f, -2.75f)
                close()
                moveToRelative(9.5f, -5.5f)
                curveToRelative(0.31f, -0.55f, 0.89f, -0.88f, 1.51f, -0.88f)
                horizontalLineToRelative(3.18f)
                curveToRelative(0.62f, 0f, 1.2f, 0.33f, 1.51f, 0.88f)
                lineToRelative(1.6f, 2.74f)
                curveToRelative(0.3f, 0.55f, 0.3f, 1.21f, 0f, 1.76f)
                lineToRelative(-1.6f, 2.74f)
                curveToRelative(-0.3f, 0.55f, -0.89f, 0.88f, -1.51f, 0.88f)
                horizontalLineToRelative(-3.18f)
                curveToRelative(-0.62f, 0f, -1.2f, -0.33f, -1.51f, -0.88f)
                lineToRelative(-1.6f, -2.74f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -1.76f)
                lineToRelative(1.6f, -2.74f)
                close()
            }
        }.build()
        return _HexagonThree24!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonThree24: ImageVector? = null
