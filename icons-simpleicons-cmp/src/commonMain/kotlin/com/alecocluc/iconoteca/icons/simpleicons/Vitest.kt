package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vitest: ImageVector
    get() {
        if (_Vitest != null) {
            return _Vitest!!
        }
        _Vitest = ImageVector.Builder(
            name = "Vitest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.545f, 23.3f)
                arcToRelative(0.613f, 0.613f, 0f, false, true, -0.895f, 0.197f)
                lineTo(0.252f, 15.936f)
                arcTo(0.61f, 0.61f, 0f, false, true, 0f, 15.439f)
                verticalLineTo(6.325f)
                curveToRelative(0f, -0.502f, 0.569f, -0.792f, 0.975f, -0.497f)
                lineToRelative(6.358f, 4.624f)
                curveToRelative(0.594f, 0.433f, 1.432f, 0.25f, 1.793f, -0.39f)
                lineTo(14.393f, 0.7f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.535f, -0.314f)
                horizontalLineToRelative(8.455f)
                arcToRelative(0.613f, 0.613f, 0f, false, true, 0.537f, 0.916f)
                close()
            }
        }.build()
        return _Vitest!!
    }

@Suppress("ObjectPropertyName")
private var _Vitest: ImageVector? = null
