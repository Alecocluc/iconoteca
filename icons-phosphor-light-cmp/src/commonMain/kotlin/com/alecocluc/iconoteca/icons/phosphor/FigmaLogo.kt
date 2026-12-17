package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FigmaLogo: ImageVector
    get() {
        if (_FigmaLogo != null) {
            return _FigmaLogo!!
        }
        _FigmaLogo = ImageVector.Builder(
            name = "FigmaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.45f, 96f)
                arcTo(38f, 38f, 0f, false, false, 160f, 26f)
                horizontalLineTo(88f)
                arcTo(38f, 38f, 0f, false, false, 67.55f, 96f)
                arcTo(38f, 38f, 0f, false, false, 69f, 160.89f)
                arcTo(42f, 42f, 0f, true, false, 134f, 196f)
                verticalLineTo(155.68f)
                arcTo(38f, 38f, 0f, true, false, 180.45f, 96f)
                close()
                moveTo(186f, 64f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(134f)
                verticalLineTo(38f)
                horizontalLineToRelative(26f)
                arcTo(26f, 26f, 0f, false, true, 186f, 64f)
                close()
                moveTo(62f, 64f)
                arcTo(26f, 26f, 0f, false, true, 88f, 38f)
                horizontalLineToRelative(34f)
                verticalLineTo(90f)
                horizontalLineTo(88f)
                arcTo(26f, 26f, 0f, false, true, 62f, 64f)
                close()
                moveToRelative(26f, 90f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, -52f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(52f)
                horizontalLineTo(88f)
                close()
                moveToRelative(34f, 42f)
                arcToRelative(30f, 30f, 0f, true, true, -30f, -30f)
                horizontalLineToRelative(30f)
                close()
                moveToRelative(38f, -42f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 160f, 154f)
                close()
            }
        }.build()
        return _FigmaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FigmaLogo: ImageVector? = null
