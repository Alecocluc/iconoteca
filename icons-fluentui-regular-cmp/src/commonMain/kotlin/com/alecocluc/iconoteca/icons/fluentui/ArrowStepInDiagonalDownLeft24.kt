package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepInDiagonalDownLeft24: ImageVector
    get() {
        if (_ArrowStepInDiagonalDownLeft24 != null) {
            return _ArrowStepInDiagonalDownLeft24!!
        }
        _ArrowStepInDiagonalDownLeft24 = ImageVector.Builder(
            name = "ArrowStepInDiagonalDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.78f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-8.22f, 8.22f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.69f)
                lineToRelative(8.22f, -8.22f)
                close()
                moveTo(6f, 21f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _ArrowStepInDiagonalDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepInDiagonalDownLeft24: ImageVector? = null
