package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flat: ImageVector
    get() {
        if (_Flat != null) {
            return _Flat!!
        }
        _Flat = ImageVector.Builder(
            name = "Flat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5455f, 17.4545f)
                verticalLineToRelative(3.2728f)
                curveTo(6.5455f, 22.5348f, 5.0802f, 24f, 3.2727f, 24f)
                reflectiveCurveTo(0f, 22.5348f, 0f, 20.7273f)
                curveToRelative(0f, -1.8075f, 1.4652f, -3.2728f, 3.2727f, -3.2728f)
                close()
                moveToRelative(8.7272f, -8.7272f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.8075f, -1.4652f, 3.2727f, -3.2727f, 3.2727f)
                horizontalLineTo(5.4545f)
                curveToRelative(-1.8074f, 0f, -3.2727f, -1.4652f, -3.2727f, -3.2727f)
                curveToRelative(0f, -1.8075f, 1.4653f, -3.2727f, 3.2727f, -3.2727f)
                close()
                moveTo(24f, 0f)
                verticalLineToRelative(3.2727f)
                curveToRelative(0f, 1.8075f, -1.4652f, 3.2728f, -3.2727f, 3.2728f)
                horizontalLineTo(7.6363f)
                curveToRelative(-1.8074f, 0f, -3.2727f, -1.4653f, -3.2727f, -3.2728f)
                reflectiveCurveTo(5.829f, 0f, 7.6364f, 0f)
                close()
            }
        }.build()
        return _Flat!!
    }

@Suppress("ObjectPropertyName")
private var _Flat: ImageVector? = null
