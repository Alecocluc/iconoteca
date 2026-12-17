package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SearchInfo24: ImageVector
    get() {
        if (_SearchInfo24 != null) {
            return _SearchInfo24!!
        }
        _SearchInfo24 = ImageVector.Builder(
            name = "SearchInfo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.1f, 17.16f)
                arcToRelative(8f, 8f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4.62f, 4.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-4.62f, -4.62f)
                close()
                moveTo(17.5f, 11f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 13f, 0f)
                close()
                moveTo(11f, 10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _SearchInfo24!!
    }

@Suppress("ObjectPropertyName")
private var _SearchInfo24: ImageVector? = null
